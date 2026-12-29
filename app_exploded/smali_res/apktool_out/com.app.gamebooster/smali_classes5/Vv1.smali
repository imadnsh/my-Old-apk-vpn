.class public abstract LVv1;
.super Ljava/lang/Object;


# static fields
.field public static final a:[I

.field public static final b:[I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    const v0, 0x7f0402ff

    const v1, 0x7f04053b

    filled-new-array {v0, v1}, [I

    move-result-object v0

    sput-object v0, LVv1;->a:[I

    const/4 v0, 0x7

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LVv1;->b:[I

    return-void

    nop

    :array_0
    .array-data 4
        0x10100b3
        0x7f04030e
        0x7f04030f
        0x7f040310
        0x7f040341
        0x7f04034b
        0x7f04034c
    .end array-data
.end method
