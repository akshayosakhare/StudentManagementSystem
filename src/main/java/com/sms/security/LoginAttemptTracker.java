package com.sms.security;

import java.util.concurrent.ConcurrentHashMap;

public class LoginAttemptTracker {

    private static final int MAX_ATTEMPTS = 5;

    private static final long LOCK_DURATION =
            5 * 60 * 1000L;

    private final ConcurrentHashMap<String, AttemptInfo>
            attempts = new ConcurrentHashMap<>();

    public boolean isLocked(String username) {

        AttemptInfo info = attempts.get(username);

        if (info == null) {
            return false;
        }

        synchronized (info) {

            if (info.lockedUntil > System.currentTimeMillis()) {
                return true;
            }

            if (info.lockedUntil != 0) {

                attempts.remove(username, info);

                return false;
            }

            return false;
        }
    }

    public void recordFailure(String username) {

        attempts.compute(username, (key, info) -> {

            if (info == null) {
                info = new AttemptInfo();
            }

            synchronized (info) {

                long now = System.currentTimeMillis();

                if (info.lockedUntil > now) {
                    return info;
                }

                if (info.lockedUntil != 0) {

                    info.failedAttempts = 0;
                    info.lockedUntil = 0;
                }

                info.failedAttempts++;

                if (info.failedAttempts >= MAX_ATTEMPTS) {

                    info.lockedUntil = now + LOCK_DURATION;
                }

                return info;
            }
        });
    }

    public void recordSuccess(String username) {

        attempts.remove(username);
    }

    private static class AttemptInfo {

        int failedAttempts;

        long lockedUntil;
    }
}