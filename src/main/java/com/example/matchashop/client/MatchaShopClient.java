package com.example.matchashop.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

/**
 * Java Client สำหรับทดสอบการเรียกใช้ Web Service
 * โค้ดนี้ใช้สำหรับการสาธิต (Demo) การเรียกใช้ REST API
 */
public class MatchaShopClient {

    private static final String BASE_URL = "http://localhost:8081/api";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===== ยินดีต้อนรับสู่ระบบ Matcha Shop Client =====");

        while (true) {
            System.out.println("\nกรุณาเลือกบริการที่ต้องการใช้:");
            System.out.println("1. แสดงรายการสินค้าทั้งหมด (Product Service)");
            System.out.println("2. ค้นหาสินค้าตามหมวดหมู่ (Product Service)");
            System.out.println("3. สร้างคำสั่งซื้อใหม่ (Order Service)");
            System.out.println("4. แสดงสินค้าแนะนำยอดนิยม (Recommendation Service)");
            System.out.println("5. แสดงสินค้าที่คล้ายกัน (Recommendation Service)");
            System.out.println("0. ออกจากโปรแกรม");

            System.out.print("เลือกตัวเลข: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // ล้างบรรทัด

            switch (choice) {
                case 1:
                    getAllProducts();
                    break;
                case 2:
                    getProductsByCategory();
                    break;
                case 3:
                    createOrder();
                    break;
                case 4:
                    getTopSellingProducts();
                    break;
                case 5:
                    getSimilarProducts();
                    break;
                case 0:
                    System.out.println("ขอบคุณที่ใช้บริการ!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("ตัวเลือกไม่ถูกต้อง กรุณาเลือกใหม่");
            }
        }
    }

    // ===== Product Service =====

    private static void getAllProducts() {
        try {
            String response = sendGetRequest(BASE_URL + "/products");
            System.out.println("รายการสินค้าทั้งหมด:");
            System.out.println(response);
        } catch (IOException e) {
            System.out.println("เกิดข้อผิดพลาดในการดึงข้อมูลสินค้า: " + e.getMessage());
        }
    }

    private static void getProductsByCategory() {
        System.out.print("กรุณาป้อนหมวดหมู่ (เช่น พรีเมียม, ทั่วไป, เครื่องดื่ม): ");
        String category = scanner.nextLine();

        try {
            String response = sendGetRequest(BASE_URL + "/products/category/" + category);
            System.out.println("สินค้าในหมวดหมู่ " + category + ":");
            System.out.println(response);
        } catch (IOException e) {
            System.out.println("เกิดข้อผิดพลาดในการดึงข้อมูลสินค้าตามหมวดหมู่: " + e.getMessage());
        }
    }

    // ===== Order Service =====

    private static void createOrder() {
        System.out.println("กำลังสร้างคำสั่งซื้อใหม่...");

        System.out.print("ชื่อลูกค้า: ");
        String customerName = scanner.nextLine();

        System.out.print("อีเมลลูกค้า: ");
        String customerEmail = scanner.nextLine();

        // สร้าง JSON สำหรับการสั่งซื้อ (ตัวอย่างง่ายๆ)
        String orderJson = String.format(
                "{"
                        + "\"customerName\": \"%s\","
                        + "\"customerEmail\": \"%s\","
                        + "\"orderDetails\": ["
                        + "{"
                        + "  \"product\": {\"id\": 1},"
                        + "  \"quantity\": 2,"
                        + "  \"price\": 450.00"
                        + "},"
                        + "{"
                        + "  \"product\": {\"id\": 3},"
                        + "  \"quantity\": 1,"
                        + "  \"price\": 65.00"
                        + "}"
                        + "]"
                        + "}",
                customerName, customerEmail);

        try {
            String response = sendPostRequest(BASE_URL + "/orders", orderJson);
            System.out.println("คำสั่งซื้อถูกสร้างเรียบร้อยแล้ว:");
            System.out.println(response);
        } catch (IOException e) {
            System.out.println("เกิดข้อผิดพลาดในการสร้างคำสั่งซื้อ: " + e.getMessage());
        }
    }

    // ===== Recommendation Service =====

    private static void getTopSellingProducts() {
        try {
            String response = sendGetRequest(BASE_URL + "/recommendations/top-selling?limit=3");
            System.out.println("สินค้าขายดี 3 อันดับแรก:");
            System.out.println(response);
        } catch (IOException e) {
            System.out.println("เกิดข้อผิดพลาดในการดึงข้อมูลสินค้าขายดี: " + e.getMessage());
        }
    }

    private static void getSimilarProducts() {
        System.out.print("กรุณาป้อนรหัสสินค้า (ID): ");
        long productId = scanner.nextLong();
        scanner.nextLine(); // ล้างบรรทัด

        try {
            String response = sendGetRequest(BASE_URL + "/recommendations/similar/" + productId);
            System.out.println("สินค้าที่คล้ายกับรหัส " + productId + ":");
            System.out.println(response);
        } catch (IOException e) {
            System.out.println("เกิดข้อผิดพลาดในการดึงข้อมูลสินค้าที่คล้ายกัน: " + e.getMessage());
        }
    }

    // ===== Utility Methods =====

    private static String sendGetRequest(String requestUrl) throws IOException {
        @SuppressWarnings("deprecation")
        URL url = new URL(requestUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");
        connection.setRequestProperty("Accept", "application/json");

        int responseCode = connection.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            return readResponse(connection);
        } else {
            throw new IOException("GET request failed with response code: " + responseCode);
        }
    }

    private static String sendPostRequest(String requestUrl, String jsonData) throws IOException {
        @SuppressWarnings("deprecation")
        URL url = new URL(requestUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("POST");
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Accept", "application/json");
        connection.setDoOutput(true);

        try (OutputStream os = connection.getOutputStream()) {
            byte[] input = jsonData.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        int responseCode = connection.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_CREATED) {
            return readResponse(connection);
        } else {
            throw new IOException("POST request failed with response code: " + responseCode);
        }
    }

    private static String readResponse(HttpURLConnection connection) throws IOException {
        StringBuilder response = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), "utf-8"))) {
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }
        }
        return response.toString();
    }
}
