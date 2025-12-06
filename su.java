class su {
    public String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        int length = Math.min(str1.length(), str2.length());

        int i;
        for (i = length; i >= 0; i--) {
            if (str1.length() % i == 0 && str2.length() % i == 0) {
                String temp = str1.substring(0, i);

                if (temp.equals(str1.substring(0, i) + str1.substring(i)) && temp.equals(str2.substring(0, i) + str2.substring(i))) {
                    return temp;
                }
            }
        }
        return "";
    }
}