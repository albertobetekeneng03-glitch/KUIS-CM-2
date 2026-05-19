package JobsheetCM2;
public class DLLPembeli {

    NodePembeli head;
    NodePembeli tail;

    int nomor = 1;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahAntrian(String nama, String hp) {

        Pembeli pb = new Pembeli(nomor++, nama, hp);

        NodePembeli baru = new NodePembeli(null, pb, null);

        if (isEmpty()) {

            head = tail = baru;

        } else {

            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }

        System.out.println("Antrean berhasil ditambahkan");
    }

    public Pembeli hapusAntrian() {

        if (isEmpty()) {
            System.out.println("Antrean kosong");
            return null;
        }

        Pembeli data = head.data;

        if (head == tail) {

            head = tail = null;

        } else {

            head = head.next;
            head.prev = null;
        }

        return data;
    }

    public void cetakAntrian() {

        if (isEmpty()) {
            System.out.println("Antrean kosong");
            return;
        }

        NodePembeli current = head;

        System.out.println("\n========== DAFTAR ANTREAN ==========");
        System.out.println("No Antrean\tNama\t\tNo HP");
        System.out.println("====================================");

        while (current != null) {

            System.out.println(
                    "A-" + String.format("%03d",
                    current.data.noAntrian)
                    + "\t\t"
                    + current.data.namaPembeli
                    + "\t\t"
                    + current.data.noHP
            );

            current = current.next;
        }
    }
}