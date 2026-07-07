public class Day02_PrimitiveTypes {
    public static void main(String[] args) {

        byte b = 100;
        System.out.println("byte:    value=" + b
                + "  min=" + Byte.MIN_VALUE
                + "  max=" + Byte.MAX_VALUE);

        short s = 30000;
        System.out.println("short:   value=" + s
                + "  min=" + Short.MIN_VALUE
                + "  max=" + Short.MAX_VALUE);

        int i = 123456789;
        System.out.println("int:     value=" + i
                + "  min=" + Integer.MIN_VALUE
                + "  max=" + Integer.MAX_VALUE);

        long l = 123456789123456789L;
        System.out.println("long:    value=" + l
                + "  min=" + Long.MIN_VALUE
                + "  max=" + Long.MAX_VALUE);

        float f = 3.14159f;
        System.out.println("float:   value=" + f
                + "  min=" + Float.MIN_VALUE
                + "  max=" + Float.MAX_VALUE);

        double d = 3.14159265358979;
        System.out.println("double:  value=" + d
                + "  min=" + Double.MIN_VALUE
                + "  max=" + Double.MAX_VALUE);

        char c = 'A';
        System.out.println("char:    value=" + c
                + "  min=" + (int) Character.MIN_VALUE
                + "  max=" + (int) Character.MAX_VALUE);

        boolean bool = true;
        System.out.println("boolean: value=" + bool
                + "  (no min/max — only true or false)");
    }
}
