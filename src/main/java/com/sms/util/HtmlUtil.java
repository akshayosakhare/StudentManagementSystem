package com.sms.util;

public final class HtmlUtil {
	
	
	private HtmlUtil() {
		
	}
	
	
	
	public static String escapeHtml(String input) {
		
		if(input == null) {
			
			return "";
		}
		
		
		StringBuilder escaped = new StringBuilder();
		
		
		for(char ch : input.toCharArray()) {
			
			
			switch(ch) {
			
			
			
			case '&':
				escaped.append("&amp;");
				break;
			
			case '<':
				escaped.append("&lt;");
				break;
			
			case '>':
				escaped.append("&gt;");
				break;
				
			case '"':
				escaped.append("&quot;");
				break;
				
			case '\'':
				escaped.append("&#39;");
				break;
				
			default:
				escaped.append(ch);
			}
		}
		
		return escaped.toString();
		
	}

}
