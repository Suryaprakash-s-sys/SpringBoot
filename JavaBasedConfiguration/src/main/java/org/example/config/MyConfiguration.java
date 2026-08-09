package org.example.config;

import org.example.Student;
import org.example.Writer;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example")
public class MyConfiguration
{
//    @Bean
//    public Student student(@Qualifier("pencil") Writer writer)
//    {
//        Student st=new Student();
//        st.setRno(23);
//        st.setWriter(writer);
//        return st;
//    }

}
