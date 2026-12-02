use std::{collections::HashMap, fs};

fn main() {
    println!("Advent of Code - Day One");

    part_1();
    part_2();
}

fn process_data() -> Vec<(i32, i32)> {
    let file_path = "../../Inputs/DayOne.txt";
    let input = fs::read_to_string(file_path).expect("File does not exist");

    let numbers: Vec<i32> = input.lines().filter_map(|line| line.trim().parse().ok()).collect();
    let mut count_map: HashMap<i32, i32> = HashMap::new();

    for num in numbers.iter() {
        if count_map.contains_key(&num) {
            let prev_count: i32 = *count_map.get_mut(&num).unwrap() + 1;
            count_map.insert(*num, prev_count);
        } else {
            count_map.insert(*num, 1);
        }
    }

    let sorted_vector: Vec<(i32, i32)> = count_map.into_iter().collect();
    sorted_vector
}

fn part_1() {
    let mut sorted_vector: Vec<(i32, i32)> = process_data();
    sorted_vector.sort_by(|a, b| b.1.cmp(&a.1));

    let result_mult: i128 = i128::from(sorted_vector[0].0) * i128::from(sorted_vector[1].0) * i128::from(sorted_vector[2].0);

    println!("Part 1 Solution: {:?}", result_mult);
}

fn part_2() {
    let mut sorted_vector: Vec<(i32, i32)> = process_data();
    sorted_vector.sort_by(|a, b| a.1.cmp(&b.1));

    let result_mult:i128 = i128::from(sorted_vector[0].0) * i128::from(sorted_vector[1].0) * i128::from(sorted_vector[2].0);

    println!("Part 2 Solution: {:?}", result_mult);
}
