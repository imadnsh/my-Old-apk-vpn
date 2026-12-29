.class public final LBl;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lzl;


# direct methods
.method public constructor <init>(Lzl;)V
    .locals 0

    iput-object p1, p0, LBl;->i:Lzl;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LBl;->i:Lzl;

    invoke-static {v0}, Lzl;->a(Lzl;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
