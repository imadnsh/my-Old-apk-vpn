.class public final synthetic LoJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(ZIILjava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LoJ;->a:I

    iput-boolean p1, p0, LoJ;->b:Z

    iput-object p4, p0, LoJ;->c:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget v0, p0, LoJ;->a:I

    iget-boolean v1, p0, LoJ;->b:Z

    iget-object v2, p0, LoJ;->c:Ljava/util/List;

    invoke-static {v0, v1, v2, p1, p2}, LrJ;->c(IZLjava/util/List;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
