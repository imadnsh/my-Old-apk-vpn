.class public final Ll60;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lj60;


# direct methods
.method public constructor <init>(Lj60;)V
    .locals 0

    iput-object p1, p0, Ll60;->i:Lj60;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    sget v0, Lj60;->f:I

    iget-object v0, p0, Ll60;->i:Lj60;

    invoke-virtual {v0}, Lj60;->b()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
