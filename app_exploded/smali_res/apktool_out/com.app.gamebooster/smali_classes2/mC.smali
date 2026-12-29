.class public final synthetic LmC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsY0;


# instance fields
.field public final synthetic a:LoC;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LoC;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LmC;->a:LoC;

    iput-object p2, p0, LmC;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LAm;Landroidx/media3/common/Timeline;)V
    .locals 2

    iget-object v0, p0, LmC;->a:LoC;

    iget-object v1, p0, LmC;->b:Ljava/lang/Object;

    invoke-virtual {v0, v1, p1, p2}, LoC;->y(Ljava/lang/Object;LAm;Landroidx/media3/common/Timeline;)V

    return-void
.end method
