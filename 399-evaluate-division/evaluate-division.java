class Solution {

    Map<String, String> parent = new HashMap<>();
    Map<String, Double> weight = new HashMap<>();

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {

        for (int i = 0; i < equations.size(); i++) {

            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);

            if (!parent.containsKey(a)) {
                parent.put(a, a);
                weight.put(a, 1.0);
            }

            if (!parent.containsKey(b)) {
                parent.put(b, b);
                weight.put(b, 1.0);
            }

            union(a, b, values[i]);
        }

        double[] result = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {

            String a = queries.get(i).get(0);
            String b = queries.get(i).get(1);

            if (!parent.containsKey(a) || !parent.containsKey(b)) {
                result[i] = -1.0;
            }
            else if (!find(a).equals(find(b))) {
                result[i] = -1.0;
            }
            else {
                result[i] = weight.get(a) / weight.get(b);
            }
        }

        return result;
    }

    public String find(String x) {

        if (!parent.get(x).equals(x)) {

            String originalParent = parent.get(x);

            String root = find(originalParent);

            weight.put(x, weight.get(x) * weight.get(originalParent));

            parent.put(x, root);
        }

        return parent.get(x);
    }

    public void union(String a, String b, double value) {

        String parentA = find(a);
        String parentB = find(b);

        if (!parentA.equals(parentB)) {

            parent.put(parentA, parentB);

            weight.put(parentA,
                    value * weight.get(b) / weight.get(a));
        }
    }
}