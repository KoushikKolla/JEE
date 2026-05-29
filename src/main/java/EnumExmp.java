import java.time.Month;

import static java.time.chrono.JapaneseEra.values;

enum month{
    JAN,FEB,MAR,APR,MAY,JUN,JUL,AUG,SEP,OCT,NOV,DEC
        }

public class EnumExmp{
    public static  void main(String[] args){
//        month x= month.APR;
//        System.out.println(x.ordinal());
        month[] values=month.values();
        for(int i=0;i<values.length;i++){
            System.out.println(values[i].ordinal());
        }
    }

}
