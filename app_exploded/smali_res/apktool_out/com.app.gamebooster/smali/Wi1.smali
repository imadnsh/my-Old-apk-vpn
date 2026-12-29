.class public final synthetic LWi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Lte0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;IIILkotlin/jvm/functions/Function1;Lte0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWi1;->a:Ljava/lang/String;

    iput p2, p0, LWi1;->b:I

    iput p3, p0, LWi1;->c:I

    iput p4, p0, LWi1;->d:I

    iput-object p5, p0, LWi1;->e:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, LWi1;->f:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0xd81

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-object v0, p0, LWi1;->a:Ljava/lang/String;

    iget v1, p0, LWi1;->b:I

    iget v2, p0, LWi1;->c:I

    iget v3, p0, LWi1;->d:I

    iget-object v4, p0, LWi1;->e:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, LWi1;->f:Lte0;

    invoke-static/range {v0 .. v7}, LH02;->a(Ljava/lang/String;IIILkotlin/jvm/functions/Function1;Lte0;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
