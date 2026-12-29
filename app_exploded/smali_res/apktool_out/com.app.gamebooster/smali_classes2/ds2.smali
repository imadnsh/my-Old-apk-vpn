.class public final Lds2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LYE1;


# direct methods
.method public constructor <init>(LYE1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYE1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lds2;->i:LYE1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lds2;->i:LYE1;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lst0;

    invoke-virtual {v0}, Lst0;->h()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
