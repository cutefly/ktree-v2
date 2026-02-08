package kr.co.kpcard.ktree.utility;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/**
 * 날짜 및 시간 관련 유틸리티 클래스.
 */
public class DateUtil {

	/**
	 * 날짜 및 시간 형식 (yyyyMMddHHmmss).
	 */
	public static String DATETIME_FORMAT = "yyyyMMddHHmmss";

	/**
	 * 하루의 초 단위.
	 */
	public static long kSecondsOfDay = 86400;
	/**
	 * 일주일의 초 단위.
	 */
	public static long kSecondsOfWeek = 604800;

	/**
	 * 요일 문자열 배열.
	 */
	public final static String[] DAY_OF_WEEK = { "일", "월", "화", "수", "목", "금", "토" };

	private static String dateTimeFormat = "yyyy-MM-dd HH:mm:ss";
	private static String dateFormat = "yyyy-MM-dd";

	/**
	 * 현재 연도를 반환합니다.
	 * 
	 * @return 현재 연도.
	 */
	public static int getCurrentYear() {
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.YEAR);
	}

	/**
	 * 현재 월을 반환합니다 (1-12).
	 * 
	 * @return 현재 월.
	 */
	public static int getCurrentMonth() {
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.MONTH) + 1;
	}

	/**
	 * 현재 일자를 반환합니다.
	 * 
	 * @return 현재 일자.
	 */
	public static int getCurrentDay() {
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.DAY_OF_MONTH);
	}

	/**
	 * 현재 시간을 반환합니다 (0-23).
	 * 
	 * @return 현재 시간.
	 */
	public static int getCurrentHour() {
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.HOUR_OF_DAY);
	}

	/**
	 * 현재 분을 반환합니다.
	 * 
	 * @return 현재 분.
	 */
	public static int getCurrentMinute() {

		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.MINUTE);
	}

	/**
	 * 현재 시간을 밀리초 단위로 반환합니다.
	 * 
	 * @return 현재 시간 (밀리초).
	 */
	public static long getCurrentTimeMillis() {
		return System.currentTimeMillis();
	}

	/**
	 * 주어진 날짜에 지정된 연수를 더합니다.
	 * 
	 * @param date  원본 날짜.
	 * @param years 더할 연수.
	 * @return 연수가 더해진 새로운 날짜.
	 */
	public static Date addYear(Date date, int years) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.YEAR, years);

		return cal.getTime();
	}

	/**
	 * 주어진 날짜에 지정된 개월 수를 더합니다.
	 * 
	 * @param date   원본 날짜.
	 * @param amount 더할 개월 수.
	 * @return 개월 수가 더해진 새로운 날짜.
	 */
	public static Date addMonth(Date date, int amount) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.MONTH, amount);

		return cal.getTime();
	}

	/**
	 * 주어진 날짜에 지정된 일 수를 더합니다.
	 * 
	 * @param date   원본 날짜.
	 * @param amount 더할 일 수.
	 * @return 일 수가 더해진 새로운 날짜.
	 */
	public static Date addDay(Date date, int amount) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.DATE, amount);

		return cal.getTime();
	}

	/**
	 * 주어진 날짜에 지정된 시간 수를 더합니다.
	 * 
	 * @param date   원본 날짜.
	 * @param amount 더할 시간 수.
	 * @return 시간 수가 더해진 새로운 날짜.
	 */
	public static Date addHour(Date date, int amount) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.HOUR, amount);

		return cal.getTime();
	}

	/**
	 * 주어진 날짜에 지정된 분 수를 더합니다.
	 * 
	 * @param date   원본 날짜.
	 * @param amount 더할 분 수.
	 * @return 분 수가 더해진 새로운 날짜.
	 */
	public static Date addMinute(Date date, int amount) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.MINUTE, amount);

		return cal.getTime();
	}

	/**
	 * 주어진 날짜에 지정된 초 수를 더합니다.
	 * 
	 * @param date   원본 날짜.
	 * @param amount 더할 초 수.
	 * @return 초 수가 더해진 새로운 날짜.
	 */
	public static Date addSecond(Date date, int amount) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.SECOND, amount);

		return cal.getTime();
	}

	/**
	 * 주어진 날짜의 연도를 반환합니다.
	 * 
	 * @param date 날짜.
	 * @return 연도.
	 */
	public static int getYear(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);

		return cal.get(Calendar.YEAR);
	}

	/**
	 * 주어진 날짜의 월을 반환합니다 (1-12).
	 * 
	 * @param date 날짜.
	 * @return 월.
	 */
	public static int getMonth(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);

		return cal.get(Calendar.MONTH) + 1;
	}

	/**
	 * 주어진 날짜의 일자를 반환합니다.
	 * 
	 * @param date 날짜.
	 * @return 일자.
	 */
	public static int getDay(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);

		return cal.get(Calendar.DAY_OF_MONTH);
	}

	/**
	 * 주어진 날짜의 시간을 반환합니다 (0-23).
	 * 
	 * @param date 날짜.
	 * @return 시간.
	 */
	public static int getHour(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);

		return cal.get(Calendar.HOUR_OF_DAY);
	}

	/**
	 * 주어진 날짜의 분을 반환합니다.
	 * 
	 * @param date 날짜.
	 * @return 분.
	 */
	public static int getMinute(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);

		return cal.get(Calendar.MINUTE);
	}

	/**
	 * 주어진 날짜의 초를 반환합니다.
	 * 
	 * @param date 날짜.
	 * @return 초.
	 */
	public static int getSecond(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);

		return cal.get(Calendar.SECOND);
	}

	/**
	 * 현재 날짜의 요일을 반환합니다 (1 = 일요일, 2 = 월요일, ..., 7 = 토요일).
	 * 
	 * @return 요일.
	 */
	public static int getDayOfWeek() {
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.DAY_OF_WEEK);
	}

	/**
	 * 주어진 날짜의 요일을 반환합니다 (1 = 일요일, 2 = 월요일, ..., 7 = 토요일).
	 * 
	 * @param date 날짜.
	 * @return 요일.
	 */
	public static int getDayOfWeek(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		return cal.get(Calendar.DAY_OF_WEEK);
	}

	/**
	 * 현재 날짜의 월 중 주차를 반환합니다.
	 * 
	 * @return 월 중 주차.
	 */
	public static int getWeekOfMonth() {
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.WEEK_OF_MONTH);
	}

	/**
	 * 주어진 날짜의 월 중 주차를 반환합니다.
	 * 
	 * @param date 날짜.
	 * @return 월 중 주차.
	 */
	public static int getWeekOfMonth(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		return cal.get(Calendar.WEEK_OF_MONTH);
	}

	/**
	 * 주어진 날짜의 연 중 주차를 반환합니다.
	 * 
	 * @param date 날짜.
	 * @return 연 중 주차.
	 */
	public static int getWeekOfYear(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		return cal.get(Calendar.WEEK_OF_YEAR);
	}

	/**
	 * 지정된 연도의 총 주차 수를 반환합니다.
	 * 
	 * @param year 연도.
	 * @return 연도의 총 주차 수.
	 */
	public static int getNumWeeksForYear(int year) {
		Calendar cal = Calendar.getInstance();
		cal.set(year, 0, 1);

		return cal.getMaximum(Calendar.WEEK_OF_YEAR);
	}

	/**
	 * 현재 날짜와 시간을 나타내는 새로운 Date 객체를 생성합니다.
	 * 
	 * @return 새로운 Date 객체.
	 */
	public static Date createDate() {
		return new Date();
	}

	/**
	 * 연, 월, 일로부터 Date 객체를 생성하고 시간은 00:00:00으로 설정합니다.
	 * 
	 * @param year  연도.
	 * @param month 월 (1-12).
	 * @param date  일자.
	 * @return Date 객체.
	 */
	public static Date createDate(int year, int month, int date) {
		Calendar cal = Calendar.getInstance();
		cal.set(year, month - 1, date, 0, 0, 0);
		cal.set(Calendar.MILLISECOND, 0);

		return cal.getTime();
	}

	/**
	 * 연, 월, 일, 시, 분, 초로부터 Date 객체를 생성합니다.
	 * 
	 * @param year   연도.
	 * @param month  월 (1-12).
	 * @param date   일자.
	 * @param hour   시간 (0-23).
	 * @param minute 분.
	 * @param second 초.
	 * @return Date 객체.
	 */
	public static Date createDate(int year, int month, int date, int hour, int minute, int second) {
		Calendar cal = Calendar.getInstance();
		cal.set(year, month - 1, date, hour, minute, second);
		cal.set(Calendar.MILLISECOND, 0);

		return cal.getTime();
	}

	/**
	 * 날짜 문자열과 지정된 형식으로부터 Date 객체를 생성합니다.
	 * 
	 * @param dateString 날짜 문자열.
	 * @param dateFormat 날짜 문자열의 형식.
	 * @return Date 객체, 파싱 실패 시 null.
	 */
	public static Date createDate(String dateString, String dateFormat) {
		SimpleDateFormat format = new SimpleDateFormat(dateFormat, Locale.getDefault());
		try {
			return format.parse(dateString);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * 현재 월의 주차 수를 반환합니다.
	 * 
	 * @return 주차 수.
	 */
	public static int getWeekCount() {
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.DAY_OF_MONTH, 1);
		int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
		int lastDay = cal.getMaximum(Calendar.DAY_OF_MONTH);
		int count = (dayOfWeek + lastDay - 1) / 7;
		if ((dayOfWeek + lastDay - 1) % 7 > 0)
			count++;

		return count;
	}

	/**
	 * 지정된 연도, 월의 주차 수를 반환합니다.
	 * 
	 * @param year  연도.
	 * @param month 월 (1-12).
	 * @return 주차 수.
	 */
	public static int getWeekCount(int year, int month) {
		Calendar cal = Calendar.getInstance();
		cal.set(year, month - 1, 1);
		int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
		int lastDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
		int count = (dayOfWeek + lastDay - 1) / 7;
		if ((dayOfWeek + lastDay - 1) % 7 > 0)
			count++;

		return count;
	}

	/**
	 * 현재 월의 마지막 날을 반환합니다.
	 * 
	 * @return 월의 마지막 날.
	 */
	public static int getLastDayOfMonth() {
		Calendar cal = Calendar.getInstance();
		return cal.getActualMaximum(Calendar.DAY_OF_MONTH);
	}

	/**
	 * 주어진 날짜의 월의 마지막 날을 반환합니다.
	 * 
	 * @param date 날짜.
	 * @return 월의 마지막 날.
	 */
	public static int getLastDayOfMonth(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);

		return cal.getActualMaximum(Calendar.DAY_OF_MONTH);
	}

	/**
	 * 현재 날짜와 시간을 "yyyy-MM-dd HH:mm:ss" 형식으로 반환합니다.
	 * 
	 * @return 형식화된 현재 날짜 및 시간 문자열.
	 */
	public static String getCurrentDateTime() {
		Calendar cal = Calendar.getInstance();
		return getDateFormatString(cal.getTime(), dateTimeFormat);
	}

	/**
	 * 현재 날짜를 "yyyy-MM-dd" 형식으로 반환합니다.
	 * 
	 * @return 형식화된 현재 날짜 문자열.
	 */
	public static String getCurrenntDate() {
		Calendar cal = Calendar.getInstance();
		return getDateFormatString(cal.getTime(), dateFormat);
	}

	/**
	 * 현재 날짜를 "yyyyMMdd" 형식의 정수로 반환합니다.
	 * 
	 * @return 현재 날짜 숫자.
	 */
	public static int getCurrenntDateNumber() {
		Calendar cal = Calendar.getInstance();
		String date = getDateFormatString(cal.getTime(), "yyyyMMdd");
		return Integer.parseInt(date);
	}

	/**
	 * 지정된 형식으로 현재 날짜를 반환합니다.
	 * 
	 * @param dateTimeFormat 원하는 날짜/시간 형식.
	 * @return 형식화된 현재 날짜 문자열.
	 */
	public static String getCurrentDate(String dateTimeFormat) {
		Calendar cal = Calendar.getInstance();
		return getDateFormatString(cal.getTime(), dateTimeFormat);
	}

	/**
	 * 주어진 날짜를 지정된 형식의 문자열로 변환합니다.
	 * 
	 * @param date           형식화할 날짜.
	 * @param dateTimeFormat 원하는 날짜/시간 형식.
	 * @return 형식화된 날짜 문자열.
	 */
	public static String getDateFormatString(Date date, String dateTimeFormat) {
		SimpleDateFormat sdf = new SimpleDateFormat(dateTimeFormat);
		return sdf.format(date);
	}

	/**
	 * 주어진 날짜의 시간 요소를 제거하고 날짜 부분만 반환합니다 (yyyy-MM-dd).
	 * 
	 * @param date 시간을 제거할 날짜.
	 * @return 시간 요소가 00:00:00으로 설정된 새로운 Date 객체.
	 */
	public static Date trimTime(Date date) {
		String dateString = getDateFormatString(date, dateFormat);
		return createDate(dateString, dateFormat);
	}

	/**
	 * 날짜 문자열을 지정된 형식과 한국어 로케일을 사용하여 Date 객체로 변환합니다.
	 * 
	 * @param format  날짜 문자열의 형식.
	 * @param strDate 날짜 문자열.
	 * @return Date 객체, 파싱 실패 시 null.
	 */
	public static Date getStringToDate(String format, String strDate) {
		try {
			Locale locale = Locale.forLanguageTag("ko-KR");
			DateFormat df = DateFormat.getDateInstance(DateFormat.LONG, Locale.US);
			df = new SimpleDateFormat(format, locale);
			Date date = (Date) df.parse(strDate);

			return date;
		} catch (ParseException e) {
			System.out.println("getStringToDate ParseException Occured!!");
			return null;
		}
	}

	/**
	 * 주어진 날짜가 포함된 주의 시작 날짜(일요일)를 반환하고 시간은 00:00:00으로 설정합니다.
	 * 
	 * @param date 원하는 주 내의 날짜.
	 * @return 주의 시작 날짜.
	 */
	public static Date getWeekStartDate(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.set(Calendar.HOUR, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);

		int dateOfWeek = cal.get(Calendar.DAY_OF_WEEK);
		int dateStart = 1 - dateOfWeek;

		cal.add(Calendar.DATE, dateStart);

		return cal.getTime();
	}

	/**
	 * 주어진 날짜가 포함된 주의 끝 날짜(토요일)를 반환하고 시간은 00:00:00으로 설정합니다.
	 * 
	 * @param date 원하는 주 내의 날짜.
	 * @return 주의 끝 날짜.
	 */
	public static Date getWeekEndDate(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.set(Calendar.HOUR, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);

		int dateOfWeek = cal.get(Calendar.DAY_OF_WEEK);
		int dateEnd = 7 - dateOfWeek;

		cal.add(Calendar.DATE, dateEnd);

		return cal.getTime();
	}

	/**
	 * 일정을 위한 날짜를 형식화합니다 (예: "yyyy년 M월 d일 (요일)").
	 * 
	 * @param date 형식화할 날짜.
	 * @return 형식화된 일정 문자열.
	 */
	public static String getDateFormatStringForSchedule(Date date) {
		return getDateFormatString(date, "yyyy년 M월 d일") + " (" + DAY_OF_WEEK[getDayOfWeek(date) - 1] + ")";
	}

	/**
	 * 시간과 분을 포함하여 일정을 위한 날짜를 형식화합니다 (예: "yyyy년 M월 d일 h시 m분 (요일)").
	 * 
	 * @param date 형식화할 날짜.
	 * @return 형식화된 일정 문자열.
	 */
	public static String getDateFormatStringForSchedule2(Date date) {
		return getDateFormatString(date, "yyyy년 M월 d일 h시 m분") + " (" + DAY_OF_WEEK[getDayOfWeek(date) - 1] + ")";
	}

	/**
	 * 일정을 위한 날짜를 형식화합니다 (예: "yyyy년 M월 d일").
	 * 
	 * @param date 형식화할 날짜.
	 * @return 형식화된 일정 문자열.
	 */
	public static String getDateFormatStringForSchedule3(Date date) {
		return getDateFormatString(date, "yyyy년 M월 d일");
	}

	/**
	 * 날짜를 "yyyyMM" 형식의 문자열로 변환합니다.
	 * 
	 * @param date 형식화할 날짜.
	 * @return 형식화된 날짜 문자열.
	 */
	public static String getDateFormatToYYYYMM(Date date) {
		return getDateFormatString(date, "yyyyMM");
	}

	/**
	 * 날짜를 "yyyyMMdd" 형식의 문자열로 변환합니다.
	 * 
	 * @param date 형식화할 날짜.
	 * @return 형식화된 날짜 문자열.
	 */
	public static String getDateFormatToYYYYMMDD(Date date) {
		return getDateFormatString(date, "yyyyMMdd");
	}

	/**
	 * 날짜를 "yyyyMMddHHmmss" 형식의 문자열로 변환합니다.
	 * 
	 * @param date 형식화할 날짜.
	 * @return 형식화된 날짜 문자열.
	 */
	public static String getDateFormatToYYYYMMDDHHMMSS(Date date) {
		return getDateFormatString(date, "yyyyMMddHHmmss");
	}

	/**
	 * 날짜를 "yyyyMMddHHmm" 형식의 문자열로 변환합니다.
	 * 
	 * @param date 형식화할 날짜.
	 * @return 형식화된 날짜 문자열.
	 */
	public static String getDateFormatToYYYYMMDDHHMM(Date date) {
		return getDateFormatString(date, "yyyyMMddHHmm");
	}

	/**
	 * 사용자 지정 형식으로 날짜를 문자열로 변환합니다.
	 * 
	 * @param date   형식화할 날짜.
	 * @param format 사용자 지정 형식 문자열.
	 * @return 형식화된 날짜 문자열.
	 */
	public static String getDateStringFormat(Date date, String format) {
		return getDateFormatString(date, format);
	}

	/**
	 * 시간을 표시하기 위해 날짜를 형식화합니다 (예: "오전 h시 m분").
	 * 
	 * @param date 형식화할 날짜.
	 * @return 형식화된 시간 문자열.
	 */
	public static String getDateFormatStringForGetTime(Date date) {
		return getDateFormatString(date, "aa h시 m분");
	}

	/**
	 * 두 날짜가 같은 날에 해당하는지 확인합니다 (시간 요소 무시).
	 * 
	 * @param date1 첫 번째 날짜.
	 * @param date2 두 번째 날짜.
	 * @return 두 날짜가 같은 날이면 true, 그렇지 않으면 false.
	 */
	public static boolean isSameDay(Date date1, Date date2) {
		boolean result = false;

		String strDate1 = getDateFormatString(date1, "yyyyMMdd");
		String strDate2 = getDateFormatString(date2, "yyyyMMdd");

		if (strDate1.equalsIgnoreCase(strDate2))
			result = true;

		return result;
	}

	/**
	 * 날짜의 요일을 한국어 문자열로 반환합니다 (예: "월", "화").
	 * 
	 * @param date 날짜.
	 * @return 요일 문자열.
	 */
	public static String getDayString(Date date) {
		return DAY_OF_WEEK[getDayOfWeek(date) - 1];
	}

	/**
	 * 현재 시간부터 시작 날짜까지의 카운트다운을 계산합니다.
	 * 결과는 "HH:mm:ss" 형식이며, 시작 날짜가 미래이면 음수가 됩니다.
	 * 
	 * @param startDate 카운트다운을 시작할 날짜.
	 * @return 카운트다운 문자열.
	 */
	public static String getCountdownFromCurrentTime(Date startDate) {
		Calendar cal = Calendar.getInstance();

		int sec = (int) ((cal.getTimeInMillis() - startDate.getTime()) / 1000);
		int day = (sec / 60 / 60 / 24);
		sec = (sec - (day * 60 * 60 * 24));
		int hour = sec / 60 / 60;
		sec = (sec - (hour * 60 * 60));
		int min = (sec / 60);
		sec = (sec - (min * 60));

		return String.format("%02d:%02d:%02d", hour * -1, min * -1, sec * -1);
	}

	/**
	 * 생년월일 문자열 (yyyyMMdd)로부터 나이를 계산합니다.
	 * 
	 * @param yyyyMMdd "yyyyMMdd" 형식의 생년월일 문자열.
	 * @return 계산된 나이 문자열, 파싱 실패 시 빈 문자열.
	 */
	public static String getAgeFromBirthDay(String yyyyMMdd) {

		String resAge = "";

		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Date birthDay = sdf.parse(yyyyMMdd);

			Calendar birth = new GregorianCalendar();
			Calendar today = new GregorianCalendar();

			birth.setTime(birthDay);
			today.setTime(new Date());

			int factor = 0;
			if (today.get(Calendar.DAY_OF_YEAR) < birth.get(Calendar.DAY_OF_YEAR)) {
				factor = -1;
			}
			resAge = Integer.toString(today.get(Calendar.YEAR) - birth.get(Calendar.YEAR) + factor);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return resAge;
	}
}