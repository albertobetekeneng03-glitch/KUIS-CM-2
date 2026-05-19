package JobsheetCM2;
public class DLLPesanan {
    
    NodePesanan head;
    NodePesanan tail;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahPesanan(int kode,
                              String menu,
                              int harga,
                              String namaPembeli) {

        Pesanan ps = new Pesanan(
                kode,
                menu,
                harga,
                namaPembeli
        );

        NodePesanan baru = new NodePesanan(null, ps, null);

        if (isEmpty()) {

            head = tail = baru;

        } else {

            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }

        System.out.println("Pesanan berhasil ditambahkan");
    }

    public void tampilPesanan() {

        if (isEmpty()) {
            System.out.println("Belum ada pesanan");
            return;
        }

        NodePesanan current = head;

        System.out.println("\n========== LAPORAN PESANAN ==========");
        System.out.println("Kode\tMenu\t\tHarga\tPembeli");
        System.out.println("=====================================");

        while (current != null) {

            System.out.println(
                    current.data.kodePesanan
                    + "\t"
                    + current.data.namaPesanan
                    + "\t\t"
                    + current.data.harga
                    + "\t"
                    + current.data.namaPembeli
            );

            current = current.next;
        }
    }
}