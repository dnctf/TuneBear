use jni::objects::{JClass, JString};
use jni::sys::jstring;
use jni::JNIEnv;

pub const CORE_VERSION: &str = "Rust Music Core 0.1.0";

pub fn core_version() -> &'static str {
    CORE_VERSION
}

#[no_mangle]
pub extern "system" fn Java_com_dnctf_rustmusic_NativeBridge_nativeCoreVersion(
    mut env: JNIEnv,
    _class: JClass,
) -> jstring {
    let value = env
        .new_string(core_version())
        .expect("JNI string allocation failed");
    value.into_raw()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn reports_expected_core_version() {
        assert_eq!(core_version(), "Rust Music Core 0.1.0");
    }
}
