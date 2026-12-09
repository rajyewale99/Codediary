class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int ans = 0;
        int n = distance.length;

        int dist1 = 0;
        int i = start;

        while (i != destination) {
            dist1 += distance[i];
            i = (i + 1) % n;
        }

        int dist2 = 0;
        i = destination;

        while (i != start) {
            dist2 += distance[i];
            i = (i + 1) % n;
        }

        ans = Math.min(dist1,dist2);
        return ans;
    }
}