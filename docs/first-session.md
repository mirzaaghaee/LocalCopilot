# LAB-01 · Read-only Linux inventory

**Objective** — establish the baseline for a vLLM compatibility decision. Run on the dedicated GPU host in Bash from the intended model storage directory. No installation, downloads, elevated privileges or service changes.

## Two-minute foundation

The GPU holds model weights, temporary working memory and the attention cache for active requests. Four-bit weights reduce one part of that budget. A checkpoint that fits on disk can still exhaust VRAM when the server starts. Free VRAM is a snapshot, so record it again under load later. System RAM and disk serve different purposes and cannot be counted as extra GPU memory.

The RTX 3090 belongs to the Ampere generation. A checkpoint label alone does not establish that the serving engine has a compatible kernel. LAB-02 will match the precise quantization format, model architecture, runtime build and driver. The CUDA version shown by the driver describes its capability. The optional CUDA compiler reports a toolkit version. They can differ. A missing compiler by itself does not decide whether a packaged runtime will work.

## Owner commands

```bash
grep '^PRETTY_NAME=' /etc/os-release
uname -m
if command -v nvidia-smi >/dev/null; then
  nvidia-smi --query-gpu=name,driver_version,memory.total,memory.free --format=csv
  nvidia-smi | grep -oE 'CUDA Version: *[0-9.]+' || echo 'CUDA capability unavailable'
else
  echo 'nvidia-smi unavailable'
fi
if command -v nvcc >/dev/null; then nvcc --version | grep release; else echo 'nvcc absent'; fi
if command -v python3 >/dev/null; then python3 --version; else echo 'python3 absent'; fi
if command -v docker >/dev/null; then docker --version; else echo 'Docker CLI absent'; fi
free -h | awk '/^Mem:/ {print "RAM total:", $2, "available:", $7}'
df -h --output=avail . | tail -n 1
```

## Expected evidence and acceptance

Return only distribution/version, CPU architecture, GPU model, driver, total/free VRAM in MiB, driver CUDA capability, toolkit/Python/Docker CLI versions or absence, total/available RAM and free disk (last line). Expect an RTX 3090 with roughly 24 GiB total VRAM. Record actual readings. Omit hostnames, usernames, paths, addresses, identifiers, screenshots and full logs. Summarize failures without private details.

Codex checks the required fields and flags mismatches. Missing driver or GPU information keeps LAB-01 open. Optional tool absence is acceptable. After explicit owner acceptance, update status in Git and hand off to LAB-02. Stop here.
