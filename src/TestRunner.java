// ดูโจทย์ วิธีทำใน README.md
// หน้าที่ของคุณ: ออกแบบ test เอง แล้วเติม check(...) ให้ครบทุก branch
public class TestRunner {

    static int pass = 0, fail = 0;

    static void check(String name, boolean ok) {
        if (ok) { pass++; System.out.println("  [PASS] " + name); }
        else    { fail++; System.out.println("  [FAIL] " + name); }
    }

    public static void main(String[] a) {
        boolean ea = false;
        assert ea = true;
        if (!ea) System.out.println("** คำเตือน: assertion ปิดอยู่ รันด้วย  java -ea TestRunner **");

        System.out.println("== Password Validation ==");

        // ตัวอย่าง assertion ปกติ (ตัวแทนกลุ่ม valid)
        check("'Abcdef12' valid", PasswordValidator.validate("Abcdef12"));

        // ตัวอย่างแพตเทิร์นทดสอบ "ต้อง throw" ด้วย try/catch
        boolean threw = false;
        try { PasswordValidator.validate(null); }
        catch (IllegalArgumentException e) { threw = true; }
        check("null -> throws IllegalArgumentException", threw);

        //R2
        check("length 7 -> false",
            !PasswordValidator.validate("Aa1xxxx"));
        check("length 8 -> true",
            PasswordValidator.validate("Aa1xxxxx"));
        check("length 20 -> true",
            PasswordValidator.validate("Aa1xxxxxxxxxxxxxxxxx"));
        check("length 21 -> false",
            !PasswordValidator.validate("Aa1xxxxxxxxxxxxxxxxxx"));

        //R3
        check("no uppercase -> false",
            !PasswordValidator.validate("abcdef12"));

        //R4
        check("no lowercase -> false",
            !PasswordValidator.validate("ABCDEF12"));

        //R5
        check("no digit -> false",
            !PasswordValidator.validate("Abcdefgh"));

        //R6
        check("contains space -> false",
            !PasswordValidator.validate("Abcd ef12"));

        //อื่นๆ
        check("length 9 -> true",
            PasswordValidator.validate("Aa1xxxxxx"));

        check("length 19 -> true",
            PasswordValidator.validate("Aa1xxxxxxxxxxxxxxxx"));

        System.out.println("==================================");
        System.out.printf("PASS %d / FAIL %d%n", pass, fail);
        System.out.println("==================================");
        System.exit(fail == 0 ? 0 : 1);
    }
}
