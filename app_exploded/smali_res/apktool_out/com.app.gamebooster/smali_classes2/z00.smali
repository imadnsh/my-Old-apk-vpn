.class public final Lz00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKF0;


# static fields
.field public static final b:Lz00;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lz00;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lz00;->b:Lz00;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "EmptySignature"

    return-object v0
.end method

.method public final updateDiskCacheKey(Ljava/security/MessageDigest;)V
    .locals 0

    return-void
.end method
