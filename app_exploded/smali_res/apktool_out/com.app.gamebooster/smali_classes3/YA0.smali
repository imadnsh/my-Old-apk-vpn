.class public final LYA0;
.super LO3;
.source "SourceFile"


# static fields
.field public static final d:LYA0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LYA0;

    const-string v1, "protected_static"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LO3;-><init>(Ljava/lang/String;Z)V

    sput-object v0, LYA0;->d:LYA0;

    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/String;
    .locals 1

    const-string v0, "protected/*protected static*/"

    return-object v0
.end method

.method public final m()LO3;
    .locals 1

    sget-object v0, LEp2;->d:LEp2;

    return-object v0
.end method
