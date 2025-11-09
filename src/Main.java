//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    try(Datei textdatei = Datei.openFile("src/numbers.txt")) {
        Integer n;
        List<Integer> list = new ArrayList<>();
        while ((n = textdatei.nextInt()) != null) {
            list.add(n);
        }
        int i = 0;
        while(!list.contains(1234567-list.get(i))) {
            i++;
        }
        System.out.println(list.get(i) + " und " + (1234567-list.get(i)) + " ergeben 1234567");
    } catch (Exception e) {
        e.printStackTrace();
    }

}
