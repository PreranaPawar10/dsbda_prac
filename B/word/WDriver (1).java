import java.io.IOException;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.fs.Path;

public class WDriver {

    public static void main(String[] args)
            throws IllegalArgumentException, IOException, ClassNotFoundException, InterruptedException {

        // Configuration object
        Configuration c = new Configuration();

        // Create Job
        Job job = new Job(c, "WordCount");

        // Set Driver class
        job.setJarByClass(WDriver.class);

        // Set Mapper and Reducer
        job.setMapperClass(WMapper.class);
        job.setReducerClass(WReducer.class);

        // ✅ THESE LINES WERE MISSING (from image)

        // Set output key and value types
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);

        // Set input and output paths
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // Execute job
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}