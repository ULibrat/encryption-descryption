

pass=0
fail=0
for input in tests/input/*.txt; do
    name=$(basename "$input")
    actual=$(java src/Main.java < "$input")
    expected=$(cat "tests/expected/$name")
    if [ "$actual" == "$expected" ]; then
        echo "PASS  $name"
        pass=$((pass + 1))
    else
        echo "FAIL  $name"
        fail=$((fail + 1))
    fi
done
echo "Passed: $pass, Failed: $fail"
