.class public final LBp2;
.super LO3;
.source "SourceFile"


# static fields
.field public static final d:LBp2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LBp2;

    const-string v1, "local"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LO3;-><init>(Ljava/lang/String;Z)V

    sput-object v0, LBp2;->d:LBp2;

    return-void
.end method
