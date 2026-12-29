.class public final synthetic Lji1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:J

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lji1;->a:Lh11;

    iput-object p2, p0, Lji1;->b:Ljava/lang/String;

    iput-object p3, p0, Lji1;->c:Ljava/lang/String;

    iput-object p4, p0, Lji1;->d:Ljava/util/List;

    iput-wide p5, p0, Lji1;->e:J

    iput-object p7, p0, Lji1;->f:Ljava/lang/String;

    iput p8, p0, Lji1;->g:I

    iput p9, p0, Lji1;->h:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lji1;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v0, p0, Lji1;->a:Lh11;

    iget-object v1, p0, Lji1;->b:Ljava/lang/String;

    iget-object v2, p0, Lji1;->c:Ljava/lang/String;

    iget-object v3, p0, Lji1;->d:Ljava/util/List;

    iget-wide v4, p0, Lji1;->e:J

    iget-object v6, p0, Lji1;->f:Ljava/lang/String;

    iget v9, p0, Lji1;->h:I

    invoke-static/range {v0 .. v9}, LR81;->d(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
