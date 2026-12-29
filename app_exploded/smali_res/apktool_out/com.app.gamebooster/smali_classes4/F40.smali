.class public LF40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH11;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getPackageList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LTj1;",
            ">;"
        }
    .end annotation

    sget-object v0, LE40;->a:Ljava/util/List;

    return-object v0
.end method


# virtual methods
.method public getModulesList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Ln11;",
            ">;>;"
        }
    .end annotation

    sget-object v0, LE40;->b:Ljava/util/List;

    return-object v0
.end method
