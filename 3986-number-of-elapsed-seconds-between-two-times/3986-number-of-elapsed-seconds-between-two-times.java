class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        int ans = 0;
        int shr = Integer.parseInt(startTime.substring(0,2));
        int ehr = Integer.parseInt(endTime.substring(0,2));
        ans += (ehr-shr)*3600;

        int smi = Integer.parseInt(startTime.substring(3,5));
        int emi = Integer.parseInt(endTime.substring(3,5));
        ans += (emi-smi)*60;

        int sse = Integer.parseInt(startTime.substring(6,8));
        int ese = Integer.parseInt(endTime.substring(6,8));
        ans += ese-sse;
        return ans;
    }
}