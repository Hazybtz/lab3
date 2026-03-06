package ru.samsonov.phonebook;

import java.util.HashMap;
import java.util.Map;

public class PhoneBook {

    private Map<String, String> data;

    public PhoneBook() {
        data = new HashMap<>();
    }

    public String add(String phone, String name) {
        return data.put(name, phone);
    }

    public void remove(String name) {
        data.remove(name);
    }

    public String getPhone(String name) {
        return data.get(name);
    }

    public boolean containsName(String name) {
        return data.containsKey(name);
    }

    public boolean containsPhone(String phone) {
        return data.containsValue(phone);
    }

    public int size() {
        return data.size();
    }

    public String[] getNames() {
        return data.keySet().toArray(new String[0]);
    }

    public String[] getPhones() {
        return data.values().toArray(new String[0]);
    }

    public String[] getPairs() {
        String[] result = new String[data.size()];
        int i = 0;

        for (String name : data.keySet()) {
            String phone = data.get(name);
            result[i++] = name + " - " + phone;
        }

        return result;
    }

    public String[] findNamesByPrefix(String prefix) {

        int count = 0;
        for (String name : data.keySet()) {
            if (name.startsWith(prefix)) {
                count++;
            }
        }

        String[] result = new String[count];
        int i = 0;

        for (String name : data.keySet()) {
            if (name.startsWith(prefix)) {
                result[i++] = name;
            }
        }

        return result;
    }

    public void clear() {
        data.clear();
    }

    public String toString() {
        String result = "Телефонный справочник:\n";

        for (String name : data.keySet()) {
            String phone = data.get(name);
            result += "Имя: " + name + ", Телефон: " + phone + "\n";
        }

        return result;
    }
}
