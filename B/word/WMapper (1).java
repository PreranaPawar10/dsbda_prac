import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class WMapper extends Mapper<LongWritable, Text, Text, IntWritable> {

    @Override
    public void map(LongWritable key, Text value, Context con)
            throws IOException, InterruptedException {

        // Convert line into words
        String[] words = value.toString().split(" ");

        // Loop through each word
        for (String word : words) {
            // Emit (word, 1)
            con.write(new Text(word), new IntWritable(1));
        }
    }
}