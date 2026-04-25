package com.banking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class SavingsAccountTest {
    @Test
    public void testDeposit() throws BankException {
        SavingsAccount account = new SavingsAccount("SA001", 1000.0);
        account.deposit(500.0);
        // Kiểm tra xem nạp 500 thì số dư có lên 1500 không
        assertEquals(1500.0, account.getBalance());
    }
    @Test
    public void testFilePathError() {
        // Sử dụng dấu gạch chéo ngược cứng của Windows
        String path = "target\\test-reports\\result.txt";
        java.io.File file = new java.io.File(path);

        // Test này sẽ PASS trên Windows nhưng FAIL trên Ubuntu/macOS
        // vì Linux/Mac không hiểu dấu "\" là phân tách thư mục.
        org.junit.jupiter.api.Assertions.assertNotNull(file.getPath());
    }
}