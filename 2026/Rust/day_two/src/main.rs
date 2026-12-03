use std::fs;

fn main() {
    println!("Advent of Code - Day Two");

    part_1();
    part_2();
}

fn part_1() {
    let file_path: &str = "../../Inputs/DayTwo.txt";
    let content: String = fs::read_to_string(file_path).expect("File does not exist");
    let input = content.trim();

    let mut dist_char: char = 'r';
    let mut total_dist: i128 = 0;

    for c in input.chars() {
        let calc_dist: i32 = calculate_dist(dist_char, c);
        total_dist = total_dist + i128::from(calc_dist);
        dist_char = c;
    }

    println!("Total Distance: {total_dist}");
}

fn part_2() {
    let file_path: &str = "../../Inputs/DayTwo.txt";
    let content: String = fs::read_to_string(file_path).expect("File does not exist");
    let input = content.trim();

    let mut counts: [i32; 6] = [0; 6];
    let colors: &str = "roygbv";

    for c in input.chars() {
        let i = colors.find(c).expect("Invalid color");
        counts[i] = counts[i] + 1;
    }

    let mut pos = 0;
    let mut total = 0;

    while let Some(dist) = (1..=6).rev().find(|d| counts[(pos + d) % 6] > 0) {
        pos = (pos + dist) % 6;
        counts[pos] = counts[pos] - 1;
        total = total + dist;
    }

    println!("Total Distance: {total}");
}

struct Distance {
    r: i32,
    o: i32,
    y: i32,
    g: i32,
    b: i32,
    v: i32
}

impl Distance {
    fn get(&self, c: char) -> i32 {
        match c {
            'r' => self.r,
            'o' => self.o,
            'y' => self.y,
            'g' => self.g,
            'b' => self.b,
            'v' => self.v,
            _ => panic!("Invalid Char: {c}"),
        }
    }
}

fn calculate_dist(start_char: char, next_char: char) -> i32  {
    let r_dist = Distance { r: 6, o: 1, y: 2, g: 3, b: 4, v: 5 };
    let o_dist = Distance { r: 5, o: 6, y: 1, g: 2, b: 3, v: 4 };
    let y_dist = Distance { r: 4, o: 5, y: 6, g: 1, b: 2, v: 3 };
    let g_dist = Distance { r: 3, o: 4, y: 5, g: 6, b: 1, v: 2 };
    let b_dist = Distance { r: 2, o: 3, y: 4, g: 5, b: 6, v: 1 };
    let v_dist = Distance { r: 1, o: 2, y: 3, g: 4, b: 5, v: 6 };

    match start_char {
        'r' => r_dist.get(next_char),
        'o' => o_dist.get(next_char),
        'y' => y_dist.get(next_char),
        'g' => g_dist.get(next_char),
        'b' => b_dist.get(next_char),
        'v' => v_dist.get(next_char),
        _ => panic!("Invalid Char: {start_char}"),
    }
}
