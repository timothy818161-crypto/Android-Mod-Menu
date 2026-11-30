
void hack_thread() {
    while (!isLibraryLoaded(targetLibName)) {
        sleep(1);
    }

    LOGI(OBFUSCATE("Library loaded successfully"));
}
