package com.kyc.BankConfig;

public class SchemaContextHolder {

private static final ThreadLocal<String> schemaHolder = new ThreadLocal<>();

public static void setSchemaType(String schema) {
schemaHolder.set(schema);
}

public static String getSchemaType() {
return schemaHolder.get();
}

public static void clear() {
schemaHolder.remove();
}

}
