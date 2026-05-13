import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class IPMapper extends Mapper<LongWritable, Text, Text, IntWritable> {

    @Override
    public void map(LongWritable key, Text value, Context con)
            throws IOException, InterruptedException {

        String line = value.toString();

        // Split by space
        String[] parts = line.split(" ");

        // First element is IP
        if (parts.length > 0) {
            String ip = parts[0];

            con.write(new Text(ip), new IntWritable(1));
        }
    }
}