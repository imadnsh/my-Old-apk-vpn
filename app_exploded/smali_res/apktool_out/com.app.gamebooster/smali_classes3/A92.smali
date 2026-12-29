.class public abstract LA92;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;

.field public static final b:Lz92;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lh92;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lh92;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LA92;->a:LYC;

    const-wide v0, 0xff4286f4L

    invoke-static {v0, v1}, LyB2;->f(J)J

    move-result-wide v0

    new-instance v2, Lz92;

    const v3, 0x3ecccccd    # 0.4f

    invoke-static {v3, v0, v1}, Lzz;->b(FJ)J

    move-result-wide v3

    invoke-direct {v2, v0, v1, v3, v4}, Lz92;-><init>(JJ)V

    sput-object v2, LA92;->b:Lz92;

    return-void
.end method
