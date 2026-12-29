.class final Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->invoke-3p2s80s(LpX0;LiX0;J)LoX0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Ldo1;",
        "LTi2;",
        "invoke",
        "(Ldo1;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $alignment:Lp7;

.field final synthetic $layoutDirection:LbJ0;

.field final synthetic $outHeight:I

.field final synthetic $outWidth:I

.field final synthetic $placeable:Leo1;


# direct methods
.method public constructor <init>(Leo1;Lp7;IILbJ0;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$placeable:Leo1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$alignment:Lp7;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$outWidth:I

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$outHeight:I

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$layoutDirection:LbJ0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ldo1;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->invoke(Ldo1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ldo1;)V
    .locals 12

    const-string v0, "$this$layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$placeable:Leo1;

    .line 3
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$alignment:Lp7;

    .line 4
    iget v2, v0, Leo1;->a:I

    .line 5
    iget v3, v0, Leo1;->b:I

    int-to-long v4, v2

    const/16 v2, 0x20

    shl-long/2addr v4, v2

    int-to-long v6, v3

    const-wide v8, 0xffffffffL

    and-long/2addr v6, v8

    or-long v3, v4, v6

    .line 6
    iget v5, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$outWidth:I

    iget v6, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$outHeight:I

    int-to-long v10, v5

    shl-long/2addr v10, v2

    int-to-long v5, v6

    and-long/2addr v5, v8

    or-long/2addr v5, v10

    move-wide v2, v3

    move-wide v4, v5

    .line 7
    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;->$layoutDirection:LbJ0;

    .line 8
    invoke-interface/range {v1 .. v6}, Lp7;->a(JJLbJ0;)J

    move-result-wide v1

    .line 9
    invoke-static {p1, v0, v1, v2}, Ldo1;->o(Ldo1;Leo1;J)V

    return-void
.end method
