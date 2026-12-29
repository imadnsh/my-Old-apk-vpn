.class public abstract LoB2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lsz0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lsz0;

    const-string v1, "PhoneskyVerificationUtils"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lsz0;-><init>(Ljava/lang/String;I)V

    sput-object v0, LoB2;->a:Lsz0;

    return-void
.end method
