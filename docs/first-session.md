# First GPU session — LAB-01 and LAB-02

Start only with authorized access to the Linux GPU machine. Use this handover for Codex.

> Run one synthetic Java request locally and then from the authorized developer workstation. Use Qwen3-Coder-30B-A3B-Instruct Q4 GGUF with llama.cpp provisionally. Keep the service private. Stop after the API smoke tests and report evidence and the next plugin task.

## Host checks

```sh
grep '^PRETTY_NAME=' /etc/os-release
nvidia-smi --query-gpu=name,driver_version,memory.total,memory.free --format=csv
nvidia-smi | grep 'CUDA Version'
nvcc --version
free -h
```

Record only relevant values. The driver CUDA capability and installed toolkit version are separate fields. Mark a missing toolkit as unknown pending verification. Never paste full host logs.

## Run and verify

1. Check free disk and VRAM, driver compatibility and artifact license. Pin the runtime build, model revision and exact quantization. Download from an approved source, verify the checksum and keep weights outside Git.
2. Install the compatible llama.cpp build. Bind the server to GPU-host loopback with one active request and 4096 total tokens. Check GPU offload and local streaming before connecting the workstation.
3. Use an authenticated SSH tunnel with both ends on loopback, or an authenticated encrypted private network restricted to that workstation. Verify the listener and denial outside the approved path. Run the [smoke tests](ai-lab-evaluation.md).
4. Report sanitized versions, reproducible settings, timings, failures and any unverified checks. Stop the test service and tunnel when idle. Continue with IDE-01 after both gates pass.
