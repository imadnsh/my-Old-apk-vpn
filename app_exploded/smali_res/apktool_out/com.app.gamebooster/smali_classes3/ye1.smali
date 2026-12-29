.class public final Lye1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lve1;


# direct methods
.method public constructor <init>(Lve1;)V
    .locals 0

    iput-object p1, p0, Lye1;->i:Lve1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lye1;->i:Lve1;

    iget-object v0, v0, Lve1;->b:Lsm0;

    return-object v0
.end method
