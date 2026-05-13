import java.io.IOException;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.mapreduce.Reducer;

public class WReducer extends Reducer<Text, IntWritable, Text, IntWritable> {

    @Override
    public void reduce(Text word, Iterable<IntWritable> values, Context con)
            throws IOException, InterruptedException {

        int sum = 0;

        // Loop through all values for a word
        for (IntWritable value : values) {
            sum += value.get();
        }

        // Output (word, total count)
        con.write(word, new IntWritable(sum));
    }
}