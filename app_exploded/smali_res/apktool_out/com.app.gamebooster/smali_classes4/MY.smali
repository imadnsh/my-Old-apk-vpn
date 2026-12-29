.class public final LMY;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lgi;

.field public final synthetic b:[Ljava/io/File;

.field public final synthetic c:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lgi;[Ljava/io/File;Landroid/app/Activity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMY;->a:Lgi;

    iput-object p2, p0, LMY;->b:[Ljava/io/File;

    iput-object p3, p0, LMY;->c:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance p2, LWh;

    iget-object v0, p0, LMY;->a:Lgi;

    invoke-direct {p2, v0}, LWh;-><init>(Lgi;)V

    :goto_0
    invoke-virtual {p2}, LWh;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, LWh;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v1, p0, LMY;->b:[Ljava/io/File;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    aget-object v0, v1, v0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget-object p2, p0, LMY;->c:Landroid/app/Activity;

    invoke-static {p2, p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->access$000(Landroid/app/Activity;Ljava/util/List;)V

    return-void
.end method
