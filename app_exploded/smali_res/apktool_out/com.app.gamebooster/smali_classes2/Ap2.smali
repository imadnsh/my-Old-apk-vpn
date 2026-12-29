.class public final LAp2;
.super LO3;
.source "SourceFile"


# static fields
.field public static final d:LAp2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LAp2;

    const-string v1, "invisible_fake"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LO3;-><init>(Ljava/lang/String;Z)V

    sput-object v0, LAp2;->d:LAp2;

    return-void
.end method
