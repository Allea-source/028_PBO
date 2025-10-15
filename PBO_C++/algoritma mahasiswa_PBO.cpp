#include <iostream>
#include <vector>
using namespace std;

int main() {
    int n;

    cout << "Masukkan jumlah mahasiswa: ";
    cin >> n;

    if (n <= 0) {
        cout << "Jumlah mahasiswa harus lebih dari 0." << endl;
        return 1;
    }

    vector<int> nilai(n);
    int nilai_tertinggi = 0;
    int nilai_terendah = 100;
    int jumlah_lulus = 0; // jumlah mahasiswa dengan nilai >= 80

    for (int i = 0; i < n; i++) {
        int input;
        cout << "Masukkan nilai mahasiswa ke-" << (i + 1) << " (0-100): ";
        cin >> input;

        // Validasi nilai
        while (input < 0 || input > 100) {
            cout << "Nilai harus antara 0 sampai 100. Ulangi: ";
            cin >> input;
        }

        nilai[i] = input;

        if (input > nilai_tertinggi) nilai_tertinggi = input;
        if (input < nilai_terendah) nilai_terendah = input;
        if (input >= 80) jumlah_lulus++;
    }

    // Output hasil
    cout << "\n=== Hasil Analisis Nilai ===" << endl;
    cout << "Nilai tertinggi : " << nilai_tertinggi << endl;
    cout << "Nilai terendah  : " << nilai_terendah << endl;
    cout << "Jumlah mahasiswa dengan nilai >= 80: " << jumlah_lulus << endl;

    return 0;
}

