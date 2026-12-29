.class public final synthetic Lta0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:LIh;

.field public final synthetic c:LKh;

.field public final synthetic d:Ln7;

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:LwB;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lh11;LIh;LKh;Ln7;IILwB;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lta0;->a:Lh11;

    iput-object p2, p0, Lta0;->b:LIh;

    iput-object p3, p0, Lta0;->c:LKh;

    iput-object p4, p0, Lta0;->d:Ln7;

    iput p5, p0, Lta0;->e:I

    iput p6, p0, Lta0;->f:I

    iput-object p7, p0, Lta0;->g:LwB;

    iput p8, p0, Lta0;->h:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lta0;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v0, p0, Lta0;->a:Lh11;

    iget-object v1, p0, Lta0;->b:LIh;

    iget-object v2, p0, Lta0;->c:LKh;

    iget-object v3, p0, Lta0;->d:Ln7;

    iget v4, p0, Lta0;->e:I

    iget v5, p0, Lta0;->f:I

    iget-object v6, p0, Lta0;->g:LwB;

    invoke-static/range {v0 .. v8}, Lje0;->a(Lh11;LIh;LKh;Ln7;IILwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
