.class public final LEp2;
.super LO3;
.source "SourceFile"


# static fields
.field public static final d:LEp2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LEp2;

    const-string v1, "protected"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LO3;-><init>(Ljava/lang/String;Z)V

    sput-object v0, LEp2;->d:LEp2;

    return-void
.end method
