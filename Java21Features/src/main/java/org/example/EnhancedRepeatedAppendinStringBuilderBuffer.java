package org.example;
/*in old approach hamko string buffer or builder ke object me kuch
repeatedly add karna padta tha to hum loop lagate the.
now in Java21 one method has introduced which is repeat().
which eliminates the need of loops.

 */
public class EnhancedRepeatedAppendinStringBuilderBuffer
{
    public static void main(String[] args)
    {
        //Old Approach
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++)
        {
            sb.append("A");//AAAAA
        }

        System.out.println(sb);



         //New approach
        StringBuilder sb1 = new StringBuilder();
        sb.append("*".repeat(5));//*****
        System.out.println(sb);
    }
}
