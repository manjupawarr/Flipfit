/**
 * 
 */
package com.czt.utils;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 
 */
public class DateTimeUtils {

	public static LocalDateTime getDisplayTime() {
		LocalTime localTime = LocalTime.now();
		LocalDateTime localDateTime = LocalDateTime.now();

		return localDateTime;

	}

}
