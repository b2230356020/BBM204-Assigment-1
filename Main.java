import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

class Main {
    public static void main(String args[]) throws IOException {

        ArrayList<Integer> volumes = CSVReader.readVolumes("src/all_stocks_5yr.csv");

        int[] inputAxis = {500, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 250000};

        double[][] random_yAxis = new double[5][inputAxis.length];
        double[][] sorted_yAxis = new double[5][inputAxis.length];
        double[][] reverslysorted_yAxis = new double[5][inputAxis.length];

        for (int i = 0; i < inputAxis.length; i++) {
            int currentSize = inputAxis[i];
            int[] currSizeArray = CSVReader.getArray(volumes, currentSize);

            int maxVal = currSizeArray[0];
            for (int val : currSizeArray) {
                if (val > maxVal) maxVal = val;
            }
            int d = (maxVal == 0) ? 1 : (int) Math.log10(maxVal) + 1;

            double sum;

            sum = 0;
            int[] sortedArray = Arrays.copyOf(currSizeArray, currentSize);
            long start1_1 = System.currentTimeMillis();
            Insertion_Sort.insertionSort(sortedArray);
            sum += (System.currentTimeMillis() - start1_1);

            for(int k = 0; k < 9; k++) {
                int[] temp = Arrays.copyOf(currSizeArray, currentSize);
                long start = System.currentTimeMillis();
                Insertion_Sort.insertionSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            random_yAxis[0][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(currSizeArray, currentSize);
                long start = System.currentTimeMillis();
                Quick_Sort.quickSort(temp, 0, temp.length - 1);
                sum += (System.currentTimeMillis() - start);
            }
            random_yAxis[1][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(currSizeArray, currentSize);
                long start = System.currentTimeMillis();
                Merge_Sort.mergeSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            random_yAxis[2][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(currSizeArray, currentSize);
                long start = System.currentTimeMillis();
                Shell_Sort.shellSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            random_yAxis[3][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(currSizeArray, currentSize);
                long start = System.currentTimeMillis();
                Radix_Sort.radixSort(temp, d);
                sum += (System.currentTimeMillis() - start);
            }
            random_yAxis[4][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(sortedArray, currentSize);
                long start = System.currentTimeMillis();
                Insertion_Sort.insertionSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            sorted_yAxis[0][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(sortedArray, currentSize);
                long start = System.currentTimeMillis();
                Quick_Sort.quickSort(temp, 0, temp.length - 1);
                sum += (System.currentTimeMillis() - start);
            }
            sorted_yAxis[1][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(sortedArray, currentSize);
                long start = System.currentTimeMillis();
                Merge_Sort.mergeSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            sorted_yAxis[2][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(sortedArray, currentSize);
                long start = System.currentTimeMillis();
                Shell_Sort.shellSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            sorted_yAxis[3][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(sortedArray, currentSize);
                long start = System.currentTimeMillis();
                Radix_Sort.radixSort(temp, d);
                sum += (System.currentTimeMillis() - start);
            }
            sorted_yAxis[4][i] = sum / 10.0;

            int[] reversedArray = new int[currentSize];
            for (int j = 0; j < currentSize; j++) {
                reversedArray[j] = sortedArray[currentSize - 1 - j];
            }

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(reversedArray, currentSize);
                long start = System.currentTimeMillis();
                Insertion_Sort.insertionSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            reverslysorted_yAxis[0][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(reversedArray, currentSize);
                long start = System.currentTimeMillis();
                Quick_Sort.quickSort(temp, 0, temp.length - 1);
                sum += (System.currentTimeMillis() - start);
            }
            reverslysorted_yAxis[1][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(reversedArray, currentSize);
                long start = System.currentTimeMillis();
                Merge_Sort.mergeSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            reverslysorted_yAxis[2][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(reversedArray, currentSize);
                long start = System.currentTimeMillis();
                Shell_Sort.shellSort(temp);
                sum += (System.currentTimeMillis() - start);
            }
            reverslysorted_yAxis[3][i] = sum / 10.0;

            sum = 0;
            for(int k = 0; k < 10; k++) {
                int[] temp = Arrays.copyOf(reversedArray, currentSize);
                long start = System.currentTimeMillis();
                Radix_Sort.radixSort(temp, d);
                sum += (System.currentTimeMillis() - start);
            }
            reverslysorted_yAxis[4][i] = sum / 10.0;

            System.out.println("Boyut " + currentSize + " için tüm testler 10'ar kez çalıştırıldı.");
        }

        System.out.println("\n=============================================================================================");
        System.out.println("                               RANDOM DATA                                    ");
        System.out.println("=============================================================================================");
        printTable(inputAxis, random_yAxis);

        System.out.println("\n=============================================================================================");
        System.out.println("                               SORTED DATA                                    ");
        System.out.println("=============================================================================================");
        printTable(inputAxis, sorted_yAxis);

        System.out.println("\n=============================================================================================");
        System.out.println("                           REVERSELY SORTED DATA                              ");
        System.out.println("=============================================================================================");
        printTable(inputAxis, reverslysorted_yAxis);

        showAndSaveChart("Random Sorting Algorithms Benchmark", inputAxis, random_yAxis);
        showAndSaveChart("Sorted Sorting Algorithms Benchmark", inputAxis, sorted_yAxis);
        showAndSaveChart("Reversly Sorted Sorting Algorithms Benchmark", inputAxis, reverslysorted_yAxis);

        double[][] fastAlgorithmsYAxis = new double[3][inputAxis.length];
        fastAlgorithmsYAxis[0] = random_yAxis[2]; // Merge
        fastAlgorithmsYAxis[1] = random_yAxis[3]; // Shell
        fastAlgorithmsYAxis[2] = random_yAxis[4]; // Radix

        XYChart fastChart = new XYChartBuilder().width(800).height(600)
                .title("Fast Sorting Algorithms (Merge, Shell, Radix) - Random Data")
                .yAxisTitle("Time in Milliseconds").xAxisTitle("Input Size").build();

        double[] doubleX = Arrays.stream(inputAxis).asDoubleStream().toArray();
        fastChart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNW);
        fastChart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);

        fastChart.addSeries("Merge Sort", doubleX, fastAlgorithmsYAxis[0]);
        fastChart.addSeries("Shell Sort", doubleX, fastAlgorithmsYAxis[1]);
        fastChart.addSeries("Radix Sort", doubleX, fastAlgorithmsYAxis[2]);

        BitmapEncoder.saveBitmap(fastChart, "Fast_Algorithms_Random.png", BitmapEncoder.BitmapFormat.PNG);
    }

    public static void printTable(int[] xAxis, double[][] yAxis) {
        String[] algorithms = {"Insertion Sort", "Quick Sort", "Merge Sort", "Shell Sort", "Radix Sort"};

        System.out.printf("%-15s", "Input Size");
        for (String algo : algorithms) {
            System.out.printf("%-18s", algo);
        }
        System.out.println("\n---------------------------------------------------------------------------------------------");

        for (int i = 0; i < xAxis.length; i++) {
            System.out.printf("%-15d", xAxis[i]);
            for (int j = 0; j < 5; j++) {
                System.out.printf("%-18.2f", yAxis[j][i]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void showAndSaveChart(String title, int[] xAxis, double[][] yAxis) throws IOException {
        XYChart chart = new XYChartBuilder().width(800).height(600).title(title)
                .yAxisTitle("Time in Milliseconds").xAxisTitle("Input Size").build();

        double[] doubleX = Arrays.stream(xAxis).asDoubleStream().toArray();

        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);

        chart.getStyler().setYAxisLogarithmic(true);

        for (int i = 0; i < yAxis.length; i++) {
            for (int j = 0; j < yAxis[i].length; j++) {
                if (yAxis[i][j] <= 0) {
                    yAxis[i][j] = 0.1;
                }
            }
        }

        chart.addSeries("Insertion Sort", doubleX, yAxis[0]);
        chart.addSeries("Quick Sort", doubleX, yAxis[1]);
        chart.addSeries("Merge Sort", doubleX, yAxis[2]);
        chart.addSeries("Shell Sort", doubleX, yAxis[3]);
        chart.addSeries("Radix Sort", doubleX, yAxis[4]);

        BitmapEncoder.saveBitmap(chart, title + ".png", BitmapEncoder.BitmapFormat.PNG);
        new SwingWrapper(chart).displayChart();
    }
}