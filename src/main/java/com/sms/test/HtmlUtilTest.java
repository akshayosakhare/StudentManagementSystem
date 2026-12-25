package com.sms.test;

import com.sms.util.HtmlUtil;

public class HtmlUtilTest {
	
	
	public static void main(String[] args) {

        String input =
                "Akshay\" <Java> & 'JSP'";

        String escaped =
                HtmlUtil.escapeHtml(input);

        System.out.println(escaped);

        System.out.println(
                "Escaping successful: "
                + escaped.equals(
                        "Akshay&quot; &lt;Java&gt; &amp; &#39;JSP&#39;"
                )
        );
    }
}