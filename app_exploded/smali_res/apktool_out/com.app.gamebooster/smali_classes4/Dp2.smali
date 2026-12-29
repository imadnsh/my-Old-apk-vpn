.class public final LDp2;
.super LO3;
.source "SourceFile"


# static fields
.field public static final d:LDp2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LDp2;

    const-string v1, "private_to_this"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LO3;-><init>(Ljava/lang/String;Z)V

    sput-object v0, LDp2;->d:LDp2;

    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/String;
    .locals 1

    const-string v0, "private/*private to this*/"

    return-object v0
.end method
