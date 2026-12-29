package SaveData;

import java.util.ArrayList;

public class LoadData
{
	private static final ArrayList<Object> data = new ArrayList<>();

	public static void Load(String[] account)
	{
		data.clear();

		if (account == null || account.length < 6)
			return;

		data.add(account[0]);
		data.add(account[1]);
		data.add(ParseInt(account[2], 0));
		data.add(ParseInt(account[3], 0));
		data.add(account[4]);
		data.add(account[5]);
	}

	public static String GetIdentifiant()
	{
		return GetString(0);
	}

	public static String GetPassword()
	{
		return GetString(1);
	}

	public static int GetHightLvl()
	{
		return GetInt(2);
	}

	public static int GetPdpId()
	{
		return GetInt(3);
	}

	public static String GetName()
	{
		return GetString(4);
	}

	public static String GetDescription()
	{
		return GetString(5);
	}

	private static String GetString(int index)
	{
		if (index < 0 || index >= data.size())
			return "";

		Object value = data.get(index);
		return value == null ? "" : String.valueOf(value);
	}

	private static int GetInt(int index)
	{
		if (index < 0 || index >= data.size())
			return -1;

		Object value = data.get(index);
		if (value instanceof Number)
			return ((Number) value).intValue();

		return ParseInt(String.valueOf(value), -1);
	}

	private static int ParseInt(String value, int defaultValue)
	{
		try
		{
			return Integer.parseInt(value);
		}
		catch (NumberFormatException | NullPointerException e)
		{
			return defaultValue;
		}
	}
}
