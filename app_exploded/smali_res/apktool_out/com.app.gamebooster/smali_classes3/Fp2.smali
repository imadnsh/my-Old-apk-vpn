.class public final LFp2;
.super LO3;
.source "SourceFile"


# static fields
.field public static final d:LFp2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LFp2;

    const-string v1, "public"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LO3;-><init>(Ljava/lang/String;Z)V

    sput-object v0, LFp2;->d:LFp2;

    return-void
.end method
