import java.io.*;
import java.util.*;

public class CSVReader {

    public static ArrayList<Integer> readVolumes(String filePath) {
        ArrayList<Integer> volumes = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;


            br.readLine();


            while ((line = br.readLine()) != null) {


                if (line.trim().isEmpty()) continue;


                String[] parts = line.split(",");


                String volumeStr = parts[5];


                int volume = Integer.parseInt(volumeStr);


                volumes.add(volume);
            }

            br.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return volumes;
    }

    public static int[] getArray(ArrayList<Integer> volumes, int N) {
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = volumes.get(i);
        }

        return arr;
    }
}