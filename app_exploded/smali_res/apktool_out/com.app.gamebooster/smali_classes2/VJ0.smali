.class public final LVJ0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LVJ0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LVJ0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LVJ0;->a:LVJ0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;II)Landroid/widget/RemoteViews;
    .locals 1

    new-instance v0, Landroid/widget/RemoteViews;

    invoke-direct {v0, p1, p2, p3}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;II)V

    return-object v0
.end method
