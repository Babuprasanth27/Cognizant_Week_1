
public class FinancialRecord {
    public static double futureAmount(double amt, double rate, int year)
    {
        if(year == 0)
        {
            return amt;
        }
        else
        {
            return futureAmount(amt, rate, year - 1) * (1 + rate);
        }
    }
}
